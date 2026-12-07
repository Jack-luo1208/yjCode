function render() {
  let children;
  let imageRef;
  let imageStyle;
  let importantForAccessibility;
  let style;
  const props = this.props;
  ({ style, importantForAccessibility } = props);
  ({ children, imageStyle, imageRef } = props);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ children: 0, style: 0, imageStyle: 0, imageRef: 0, importantForAccessibility: 0 }));
  const size = closure_1_1.default(style);
  const obj = { accessibilityIgnoresInvertColors: true, importantForAccessibility, style, ref: this._captureRef, children: null };
  const obj1 = {};
  const jsxs = closure_1_4.jsxs;
  const jsx = closure_1_4.jsx;
  const _default = closure_1_0.default;
  const _default2 = closure_1_3.default;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  obj1.importantForAccessibility = importantForAccessibility;
  const items = [, , ];
  items[0] = closure_1_2.default.absoluteFill;
  let width;
  if (size != null) {
    width = size.width;
  }
  const size1 = { width, height: null };
  let height;
  if (size != null) {
    height = size.height;
  }
  size1.height = height;
  items[1] = size1;
  items[2] = imageStyle;
  obj1.style = items;
  obj1.ref = imageRef;
  const items1 = [, ];
  items1[0] = jsx(_default2, obj1);
  items1[1] = children;
  obj.children = items1;
  return jsxs(_default, obj);
}
