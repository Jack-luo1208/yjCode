function f8900(arg0, arg1, arg2) {
  const tmp = closure_15(arg1, arg1.isPreloaded === true);
  const tmp2 = closure_1;
  if (closure_1[arg1.name] >= undefined) {
    const obj1 = { route: null, navigation: null, options: null, render: null };
    obj1.route = arg1;
    obj1.navigation = tmp;
    obj1.options = {};
    obj1.render = function render() { /* body not rendered: F10628 */ };
    arg0[arg1.key] = obj1;
    return arg0;
  } else {
    let found;
    let bound;
    const tmp36 = closure_10[arg1.key];
    if (typeof closure_17 !== "function") {
      const merged = Object.assign();
    }
    closure_0 = arg1;
    closure_1 = tmp;
    const items = [, , ];
    items[0] = closure_5;
    const props = tmp3.props;
    if (tmp2[arg1.name].options) {
      const options = tmp3.options;
      const _Boolean = Boolean;
      found = options.filter(Boolean);
    } else {
      found = [];
    }
    const applyArgumentsResult = HermesBuiltin.applyArguments(found, 1);
    items[applyArgumentsResult] = props.options;
    items[applyArgumentsResult + 1] = tmp36;
    const reduced = items.reduce(() => { /* body not rendered: F10626 */ }, {});
    const state = closure_0[arg2].state;
    if (typeof closure_18 !== "function") {
      const merged1 = Object.assign();
    }
    closure_129_0 = arg1;
    const props2 = tmp13.props;
    let layout = props2.layout;
    if (layout > null) {
      layout = tmp13.layout;
    }
    if (layout > null) {
      layout = closure_6;
    }
    function clearOptions() { /* body not rendered: F10627 */ }
    const obj = { navigation: null, route: null, screen: null, routeState: null, options: null, clearOptions: null, emitRemovalEvent: null };
    obj.navigation = tmp;
    obj.route = arg1;
    obj.screen = props2;
    obj.routeState = state;
    obj.options = reduced;
    obj.clearOptions = clearOptions;
    obj.emitRemovalEvent = closure_16;
    const jsxResult = closure_1_2().jsx(closure_1_7.SceneView, obj);
    let layoutResult = jsxResult;
    if (layout <= null) {
      const obj8 = { route: null, navigation: null, options: null, theme: null, children: null };
      obj8.route = arg1;
      obj8.navigation = tmp;
      obj8.options = reduced;
      obj8.theme = closure_9;
      obj8.children = jsxResult;
      layoutResult = layout(obj8);
    }
    let activityEnabled = props2.activityEnabled;
    if (activityEnabled > null) {
      activityEnabled = closure_2;
    }
    if (typeof activityEnabled === "number") {
      const _Number = Number;
      if (!Number.isNaN(activityEnabled)) {
        bound = activityEnabled;
      }
    } else if (activityEnabled) {
      const _Math = Math;
      bound = Math.max(1, tmp21);
    }
    const obj9 = { activityThreshold: null, activityDisabled: null, children: null };
    obj9.activityThreshold = bound;
    obj9.activityDisabled = activityEnabled === false;
    const jsx = closure_1_2().jsx;
    const NavigationActivityProvider = closure_1_4.NavigationActivityProvider;
    const obj10 = { value: null, children: null };
    obj10.value = closure_14;
    const jsx2 = closure_1_2().jsx;
    const Provider = closure_1_5.NavigationBuilderContext.Provider;
    const obj11 = { route: null, navigation: null, children: null };
    obj11.route = arg1;
    obj11.navigation = tmp;
    obj11.children = layoutResult;
    obj10.children = closure_1_2().jsx(closure_1_6.NavigationProvider, obj11);
    obj9.children = jsx2(Provider, obj10);
    closure_130_0 = jsx(NavigationActivityProvider, obj9, arg1.key);
    const obj12 = { route: null, navigation: null, render: null, options: null, routeSource: null };
    obj12.route = arg1;
    obj12.navigation = tmp;
    obj12.render = function render() { /* body not rendered: F10629 */ };
    obj12.options = reduced;
    let routeSource;
    const key = arg1.key;
    if (tmp2[arg1.name] != null) {
      routeSource = tmp32.props.routeSource;
    }
    obj12.routeSource = routeSource;
    arg0[key] = obj12;
    return arg0;
  }
}
