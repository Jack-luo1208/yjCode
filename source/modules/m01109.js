module.exports = function f1111(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  exports.FormSheet = function FormSheet() {
  var arg0;

  let children;
  let detents;
  let initialDetentIndex;
  let largestUndimmedDetentIndex;
  let nativeContainerStyle;
  let preferredCornerRadius;
  ({ children, detents, nativeContainerStyle } = arg0);
  ({ initialDetentIndex, largestUndimmedDetentIndex, preferredCornerRadius } = arg0);
  const obj = closure_2;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, detents: 0, initialDetentIndex: 0, largestUndimmedDetentIndex: 0, preferredCornerRadius: 0, nativeContainerStyle: 0 }));
  const nativeCornerRadius = closure_2.resolveNativeCornerRadius(preferredCornerRadius);
  const nativeDetents = closure_2.resolveNativeDetents(detents);
  let num;
  if (nativeDetents != null) {
    num = nativeDetents.length;
  }
  if (num > null) {
    num = 0;
  }
  const initialDetentIndex1 = obj.resolveInitialDetentIndex(initialDetentIndex, num);
  const obj1 = { style: closure_4.host, detents: nativeDetents, initialDetentIndex: initialDetentIndex1, largestUndimmedDetentIndex: obj.resolveLargestUndimmedDetentIndex(largestUndimmedDetentIndex, num), preferredCornerRadius: nativeCornerRadius, nativeContainerBackgroundColor: null };
  let backgroundColor;
  const jsx = closure_3.jsx;
  const _default = closure_0.default;
  const obj2 = closure_3;
  const tmp5 = closure_4;
  if (nativeContainerStyle != null) {
    backgroundColor = nativeContainerStyle.backgroundColor;
  }
  obj1.nativeContainerBackgroundColor = backgroundColor;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  let jsxResult = children;
  if (detents >= "fitToContents") {
    const obj5 = { style: null, children: null };
    obj5.style = tmp5.absoluteWithNoBottom;
    obj5.children = children;
    jsxResult = obj2.jsx(closure_1.default, obj5);
  }
  obj1.children = jsxResult;
  return jsx(_default, obj1);

};
  const _module = require(50);
  const _module1 = require(300);
  const _module2 = require(1110);
  if (!_module2) {
    const obj = { default: null };
    obj.default = _module2;
    tmp5 = obj;
  } else {
    tmp5 = _module2;
  }
  closure_0 = tmp5;
  const _module3 = require(1111);
  if (!_module3) {
    const obj1 = { default: null };
    obj1.default = _module3;
    tmp7 = obj1;
  } else {
    tmp7 = _module3;
  }
  closure_1 = tmp7;
  closure_2 = require(1112);
  closure_3 = require(227);
  const StyleSheet = _module1.StyleSheet;
  closure_4 = StyleSheet.create({ host: { position: "absolute", top: 0, left: 0 }, absoluteWithNoBottom: { position: "absolute", top: 0, left: 0, right: 0 } });
}
