* Test 1 (sin reflexión): Falla el conteo de cierres (esperado 0, hay 1). Por qué: sin @Transactional, save(cierre) ejecuta un INSERT + COMMIT inmediato y, al saltar la excepción, no hay transacción activa que haga rollback.
  
  
  
  Test 2 (semana completa): Falla que las jornadas queden cerradas en BD. Por qué: las jornadas quedan detached al cerrar su transacción el repositorio; sin @Transactional ni save(), no hay dirty checking ni UPDATE (el DTO pasa porque se calcula en memoria).
  
  
  
  Conclusión: @Transactional garantiza atomicidad (rollback del INSERT) y dirty checking (persistir cambios sin save()). Con ella restaurada, ambos tests pasan.
  
  
