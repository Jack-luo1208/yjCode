function render() {
  const props = this.props;
  let flag = props.stickySectionHeadersEnabled;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ stickySectionHeadersEnabled: 0 }));
  if (flag > null) {
    flag = false;
  }
  const obj = {};
  const jsx = closure_1_0.jsx;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.stickySectionHeadersEnabled = flag;
  obj.ref = this._captureRef;
  obj.getItemCount = function getItemCount() { /* body not rendered: F8376 */ };
  obj.getItem = function getItem() { /* body not rendered: F8377 */ };
  return jsx(closure_1_1, obj);
}
