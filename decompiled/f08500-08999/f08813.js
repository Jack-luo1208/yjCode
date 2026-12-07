function f8813() {
  const stateForDeclaredRoutes = closure_1_8.getStateForDeclaredRoutes(closure_1_15, closure_1_10);
  let tmp4 = stateForDeclaredRoutes;
  const tmp2 = closure_1_10;
  if (!closure_2_18.isArrayEqual(stateForDeclaredRoutes.routeNames, closure_1_10)) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, stateForDeclaredRoutes);
    obj.routeNames = tmp2;
    tmp4 = obj;
  }
  return tmp4;
}
