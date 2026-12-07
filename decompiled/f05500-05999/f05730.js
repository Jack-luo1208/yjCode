function ScreenStackHeaderSearchBarView(arg0) {
  const obj = {};
  const jsx = closure_1_6.jsx;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.type = "searchBar";
  obj.synchronousShadowStateUpdatesEnabled = closure_1_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled;
  obj.style = closure_1_14.headerSubview;
  return jsx(closure_1_7, obj);
}
