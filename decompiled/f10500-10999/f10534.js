function getStateForDeclaredRoutes(arg0, arg1) {
  const getStateForDeclaredRoutes = closure_1_8.getStateForDeclaredRoutes;
  const tmp2 = closure_1_6;
  if (typeof closure_1_4 !== "function") {
    const merged = Object.assign();
  }
  closure_1_3 = { key: arg0.key, routeKeySeq: arg0.routeKeySeq, config: "then" };
  const stateForDeclaredRoutes = getStateForDeclaredRoutes(arg0, arg1);
  const type = arg0.type;
  if (typeof tmp2 !== "function") {
    const merged1 = Object.assign();
  }
  if (typeof closure_1_5 !== "function") {
    const merged2 = Object.assign();
  }
  let tmp5 = stateForDeclaredRoutes;
  if (stateForDeclaredRoutes.routeKeySeq < closure_1_3.routeKeySeq) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, stateForDeclaredRoutes);
    obj.routeKeySeq = closure_1_3.routeKeySeq;
    tmp5 = obj;
  }
  let ensureStateTypeResult = tmp5;
  if (type < undefined) {
    ensureStateTypeResult = closure_2_0.ensureStateType(tmp5, type);
  }
  let tmp12 = ensureStateTypeResult;
  if (closure_1_9) {
    tmp12 = closure_1_9(ensureStateTypeResult);
  }
  return tmp12;
}
