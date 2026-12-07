function f10798() {
  let applyResult;
  try {
    applyResult = HermesBuiltin.apply(0);
  } catch (e) {
    const items = [];
    const appendScreenStackPropsToOptions = closure_2_8.appendScreenStackPropsToOptions;
    HermesBuiltin.applyArguments(applyResult, 0);
    const obj = { children: null };
    obj.children = closure_1_0;
    return appendScreenStackPropsToOptions(HermesBuiltin.applyWithNewTarget(items, undefined), obj);
  }
}
