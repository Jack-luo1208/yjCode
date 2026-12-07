function ScreenStackHeaderBackButtonImage(arg0) {
  let jsx;
  let jsx2;
  const element = { type: "back", style: closure_1_14.headerSubview, synchronousShadowStateUpdatesEnabled: closure_1_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled, children: null };
  const obj1 = { resizeMode: "center", fadeDuration: 0 };
  ({ jsx, jsx: jsx2 } = closure_1_6);
  const Image = closure_1_0.Image;
  HermesBuiltin.arraySpread(obj1, arg0);
  element.children = jsx2(Image, obj1);
  return jsx(closure_1_7, element);
}
