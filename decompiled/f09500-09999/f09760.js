function popNestedStackToTop(arg0) {
  closure_129_0 = arg0;
  const routes = closure_1_1.routes;
  const found = routes.find(function() { /* body not rendered: F10867 */ });
  let state;
  if (found != null) {
    state = found.state;
  }
  let key;
  if (state != null) {
    key = state.key;
  }
  if (key) {
    const obj = {};
    const StackActions = closure_2_5.StackActions;
    HermesBuiltin.arraySpread(obj, StackActions.popToTop());
    obj.target = state.key;
    closure_1_0(obj);
  }
}
