function prepareConfigResources(arg0, arg1) {
  const tmp = arg0;
  if (tmp) {
    closure_4.validatePathConfig(arg0);
  }
  let initialRouteName;
  if (arg0 != null) {
    initialRouteName = arg0.initialRouteName;
  }
  const items = [];
  if (initialRouteName) {
    const obj = { initialRouteName: null, parentScreens: null };
    obj.initialRouteName = arg0.initialRouteName;
    obj.parentScreens = [];
    items.push(obj);
  }
  let screens;
  if (arg0 != null) {
    screens = arg0.screens;
  }
  closure_0 = items;
  if (screens >= undefined) {
    screens = {};
  }
  closure_1 = screens;
  const items1 = [];
  const concat = items1.concat;
  const keys = Object.keys(screens);
  const items2 = [];
  HermesBuiltin.applyArguments(keys.map(() => { /* body not rendered: F8765 */ }), 0);
  const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items2, items1);
  const mapped = applyWithNewTargetResult.map(closure_3.appendIsInitial(items));
  const sorted = mapped.sort(closure_3.getRouteConfigSorter(arg1));
  const reduced = sorted.reduce(() => { /* body not rendered: F8766 */ }, {});
  const obj1 = { initialRoutes: items, configs: sorted, configWithRegexes: sorted.map(function() { /* body not rendered: F8767 */ }) };
  return obj1;
}
