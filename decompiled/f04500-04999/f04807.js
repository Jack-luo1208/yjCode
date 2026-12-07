function NavigatorSlot() {
  const obj = closure_1_3();
  const useResult = obj.use(closure_1_13);
  if (useResult) {
    const state = useResult.state;
    let key;
    const descriptors = useResult.descriptors;
    if (state.routes[state.index] != null) {
      key = tmp5.key;
    }
    let tmp8 = null;
    if (key) {
      let renderResult;
      if (descriptors[key] != null) {
        renderResult = obj2.render();
      }
      if (renderResult > null) {
        renderResult = null;
      }
      tmp8 = renderResult;
    }
    return tmp8;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useNavigatorContext must be used within a <Navigator />");
    throw error;
  }
}
