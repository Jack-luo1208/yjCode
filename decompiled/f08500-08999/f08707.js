function f8707(arg0) {
  try {
  } catch (e) {
    const tmp4 = closure_1_0(arg0);
    closure_129_0 = tmp4;
    let type = closure_1_2;
    if (closure_1_2 > null) {
      type = tmp4.type;
    }
    closure_129_1 = type;
    closure_129_2 = function ensureType() { /* body not rendered: F10528 */ };
    closure_129_3 = { key: "", routeKeySeq: 0 };
    closure_129_4 = function start() { /* body not rendered: F10529 */ };
    closure_129_5 = function stamp() { /* body not rendered: F10530 */ };
    closure_129_6 = function finish() { /* body not rendered: F10531 */ };
    const obj = {};
    HermesBuiltin.arraySpread(obj, tmp4);
    obj.getStateForAction = function getStateForAction() { /* body not rendered: F10532 */ };
    closure_129_7 = obj;
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, obj);
    const obj5 = { baseRouter: null, options: null, nextKey: null };
    obj5.baseRouter = obj;
    obj5.options = arg0;
    obj5.nextKey = function nextKey() { /* body not rendered: F10533 */ };
    HermesBuiltin.arraySpread(obj1, closure_1_1(obj5));
    obj1.type = type;
    closure_129_8 = obj1;
    closure_129_9 = obj1.normalizeState;
    const obj6 = {};
    HermesBuiltin.arraySpread(obj6, obj1);
    obj6.getStateForDeclaredRoutes = function getStateForDeclaredRoutes() { /* body not rendered: F10534 */ };
    obj6.getStateForRouteFocus = function getStateForRouteFocus() { /* body not rendered: F10535 */ };
    obj6.getStateForAction = function getStateForAction() { /* body not rendered: F10536 */ };
    return obj6;
  }
}
