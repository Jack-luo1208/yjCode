function render() {
  let tintColor;
  let title;
  let titleColor;
  const props = this.props;
  ({ tintColor, titleColor, title } = props);
  const obj = {};
  const jsx = closure_1_2.jsx;
  const _default = closure_1_1.default;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, props, Object.assign({ tintColor: 0, titleColor: 0, title: 0 })));
  ({ _setNativeRef: obj.ref, _onRefresh: obj.onRefresh } = this);
  return jsx(_default, obj);
}
