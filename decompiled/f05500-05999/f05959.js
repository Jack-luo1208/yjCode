function render() {
  let children;
  let maskElement;
  const self = this;
  const props = this.props;
  ({ maskElement, children } = props);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ maskElement: 0, children: 0 }));
  if (closure_1_0.isValidElement(maskElement)) {
    const obj1 = {};
    const jsxs = closure_1_2.jsxs;
    HermesBuiltin.arraySpread(obj1, arraySpreadResult);
    const obj4 = { pointerEvents: "none", style: null, children: null };
    obj4.style = closure_1_1.StyleSheet.absoluteFill;
    obj4.children = maskElement;
    const items = [, ];
    items[0] = closure_1_2.jsx(closure_1_1.View, obj4);
    items[1] = children;
    obj1.children = items;
    return jsxs(closure_1_3, obj1);
  } else {
    if (!self._hasWarnedInvalidRenderMask) {
      const _console = console;
      console.warn("MaskedView: Invalid `maskElement` prop was passed to MaskedView. Expected a React Element. No mask will render.");
      self._hasWarnedInvalidRenderMask = true;
    }
    const obj = {};
    const jsx = closure_1_2.jsx;
    const View = closure_1_1.View;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    obj.children = children;
    return jsx(View, obj);
  }
}
