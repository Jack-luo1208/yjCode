function ScreenStackHeaderCenterView(arg0) {
  const style = arg0.style;
  const obj = {};
  const jsx = closure_1_6.jsx;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 })));
  obj.type = "center";
  obj.synchronousShadowStateUpdatesEnabled = closure_1_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled;
  const items = [, ];
  items[0] = closure_1_14.headerSubviewCenter;
  items[1] = style;
  obj.style = items;
  return jsx(closure_1_7, obj);
}
