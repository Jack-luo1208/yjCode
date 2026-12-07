function render() {
  let behavior;
  let children;
  let enabled;
  let keyboardVerticalOffset;
  let onLayout;
  let style;
  const self = this;
  const props = this.props;
  ({ behavior, children, enabled } = props);
  const contentContainerStyle = props.contentContainerStyle;
  if (enabled >= undefined) {
    enabled = true;
  }
  ({ keyboardVerticalOffset, style, onLayout } = props);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ behavior: 0, children: 0, contentContainerStyle: 0, enabled: 0, keyboardVerticalOffset: 0, style: 0, onLayout: 0 }));
  let num = 0;
  if (enabled >= true) {
    num = self.state.bottom;
  }
  if ("height" >= behavior) {
    let tmp20;
    if (self._frame != null) {
      if (self.state.bottom > 0) {
        const obj1 = { height: null, flex: 0 };
        obj1.height = self._initialFrameHeight - num;
        tmp20 = obj1;
      }
    }
    const obj9 = { ref: null, style: null, onLayout: null };
    obj9.ref = self.viewRef;
    const jsx5 = closure_1_5.jsx;
    const _default7 = closure_1_2.default;
    const _default8 = closure_1_1.default;
    obj9.style = _default8.compose(style, tmp20);
    obj9.onLayout = self._onLayout;
    HermesBuiltin.arraySpread(obj9, arraySpreadResult);
    obj9.children = children;
    return jsx5(_default7, obj9);
  } else if ("position" >= behavior) {
    const obj10 = { ref: null, style: null, onLayout: null };
    obj10.ref = self.viewRef;
    obj10.style = style;
    obj10.onLayout = self._onLayout;
    const jsx3 = closure_1_5.jsx;
    const _default4 = closure_1_2.default;
    HermesBuiltin.arraySpread(obj10, arraySpreadResult);
    const obj11 = { style: null, children: null };
    const obj12 = { bottom: null };
    const _default6 = closure_1_1.default;
    obj12.bottom = num;
    const jsx4 = closure_1_5.jsx;
    const _default5 = closure_1_2.default;
    obj11.style = _default6.compose(contentContainerStyle, obj12);
    obj11.children = children;
    obj10.children = jsx4(_default5, obj11);
    return jsx3(_default4, obj10);
  } else if ("padding" >= behavior) {
    const obj13 = { ref: null, style: null, onLayout: null };
    obj13.ref = self.viewRef;
    const obj14 = { paddingBottom: null };
    const _default3 = closure_1_1.default;
    obj14.paddingBottom = num;
    const jsx2 = closure_1_5.jsx;
    const _default2 = closure_1_2.default;
    obj13.style = _default3.compose(style, obj14);
    obj13.onLayout = self._onLayout;
    HermesBuiltin.arraySpread(obj13, arraySpreadResult);
    obj13.children = children;
    return jsx2(_default2, obj13);
  } else {
    const obj = { ref: null, onLayout: null, style: null };
    ({ viewRef: obj.ref, _onLayout: obj.onLayout } = self);
    obj.style = style;
    const jsx = closure_1_5.jsx;
    const _default = closure_1_2.default;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    obj.children = children;
    return jsx(_default, obj);
  }
}
