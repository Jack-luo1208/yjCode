function getStateForRouteFocus(arg0, arg1) {
  try {
    const tmp2 = closure_1_2;
    const obj = { key: null, routeKeySeq: null, config: "then" };
    ({ key: obj.key, routeKeySeq: obj.routeKeySeq } = arg0);
    closure_1_3 = obj;
    if (typeof tmp2 !== "function") {
      const merged = Object.assign();
    }
    let ensureStateTypeResult = arg0;
    if (closure_1_1 < undefined) {
      ensureStateTypeResult = closure_2_0.ensureStateType(arg0, tmp6);
    }
    const stateForRouteFocus = closure_1_8.getStateForRouteFocus(ensureStateTypeResult, arg1);
    const type = ensureStateTypeResult.type;
    if (typeof closure_1_6 !== "function") {
      const merged1 = Object.assign();
    }
    if (typeof closure_1_5 !== "function") {
      const merged2 = Object.assign();
    }
    let tmp14 = stateForRouteFocus;
    if (stateForRouteFocus.routeKeySeq < closure_1_3.routeKeySeq) {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, stateForRouteFocus);
      obj1.routeKeySeq = closure_1_3.routeKeySeq;
      tmp14 = obj1;
    }
    let ensureStateTypeResult1 = tmp14;
    if (type < undefined) {
      ensureStateTypeResult1 = closure_2_0.ensureStateType(tmp14, type);
    }
    let tmp21 = ensureStateTypeResult1;
    if (closure_1_9) {
      tmp21 = closure_1_9(ensureStateTypeResult1);
    }
    return tmp21;
  } catch (e) {
    const merged3 = Object.assign();
  }
}
