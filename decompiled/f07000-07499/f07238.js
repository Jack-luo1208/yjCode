function FormSheet(arg0) {
  let children;
  let detents;
  let initialDetentIndex;
  let largestUndimmedDetentIndex;
  let nativeContainerStyle;
  let preferredCornerRadius;
  ({ children, detents, nativeContainerStyle } = arg0);
  ({ initialDetentIndex, largestUndimmedDetentIndex, preferredCornerRadius } = arg0);
  const obj = closure_1_2;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, detents: 0, initialDetentIndex: 0, largestUndimmedDetentIndex: 0, preferredCornerRadius: 0, nativeContainerStyle: 0 }));
  const nativeCornerRadius = closure_1_2.resolveNativeCornerRadius(preferredCornerRadius);
  const nativeDetents = closure_1_2.resolveNativeDetents(detents);
  let num;
  if (nativeDetents != null) {
    num = nativeDetents.length;
  }
  if (num > null) {
    num = 0;
  }
  const initialDetentIndex1 = obj.resolveInitialDetentIndex(initialDetentIndex, num);
  const obj1 = { style: closure_1_4.host, detents: nativeDetents, initialDetentIndex: initialDetentIndex1, largestUndimmedDetentIndex: obj.resolveLargestUndimmedDetentIndex(largestUndimmedDetentIndex, num), preferredCornerRadius: nativeCornerRadius, nativeContainerBackgroundColor: null };
  let backgroundColor;
  const jsx = closure_1_3.jsx;
  const _default = closure_1_0.default;
  const obj2 = closure_1_3;
  const tmp5 = closure_1_4;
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
    jsxResult = obj2.jsx(closure_1_1.default, obj5);
  }
  obj1.children = jsxResult;
  return jsx(_default, obj1);
}
