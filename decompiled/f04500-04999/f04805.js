function SlotContent(arg0) {
  const state = arg0.state;
  let key;
  const descriptors = arg0.descriptors;
  if (state.routes[state.index] != null) {
    key = tmp.key;
  }
  let tmp3 = null;
  if (key) {
    let renderResult;
    if (descriptors[key] != null) {
      renderResult = obj.render();
    }
    if (renderResult > null) {
      renderResult = null;
    }
    tmp3 = renderResult;
  }
  return tmp3;
}
