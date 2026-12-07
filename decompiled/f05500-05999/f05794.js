function FullWindowOverlay(arg0) {
  let height;
  let width;
  const windowDimensions = closure_1_0.useWindowDimensions();
  ({ width, height } = windowDimensions);
  console.warn("Using FullWindowOverlay is only valid on iOS devices.");
  const obj = {};
  const jsx = closure_1_1.jsx;
  const View = closure_1_0.View;
  HermesBuiltin.arraySpread(obj, arg0);
  return jsx(View, obj);
}
