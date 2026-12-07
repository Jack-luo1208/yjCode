function describe(arg0) {
  if (arg0.key < undefined) {
    const tmp12 = closure_19[arg0.key];
    if (tmp12) {
      return tmp12;
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Couldn't find a route with the key " + arg0.key + ".");
      throw error;
    }
  } else {
    const tmp17 = closure_1[arg0.name];
    if (tmp17) {
      let found;
      const obj1 = { key: null, name: null };
      ({ name: obj3.key, name: obj3.name } = arg0);
      const tmp3 = closure_15(obj1, false);
      const obj6 = { route: null, navigation: null, options: null, render: null, routeSource: null };
      obj6.route = arg0;
      obj6.navigation = tmp3;
      if (typeof closure_17 !== "function") {
        const merged = Object.assign();
      }
      closure_0 = arg0;
      closure_1 = tmp3;
      const items = [, , ];
      items[0] = closure_5;
      const props = tmp5.props;
      if (tmp16[arg0.name].options) {
        const options = tmp5.options;
        const _Boolean = Boolean;
        found = options.filter(Boolean);
      } else {
        found = [];
      }
      const obj7 = {};
      const applyArgumentsResult = HermesBuiltin.applyArguments(found, 1);
      items[applyArgumentsResult] = props.options;
      items[applyArgumentsResult + 1] = obj7;
      obj6.options = items.reduce(() => { /* body not rendered: F10626 */ }, {});
      obj6.render = function render() { /* body not rendered: F10631 */ };
      obj6.routeSource = tmp17.props.routeSource;
      return obj6;
    } else {
      const obj = { route: null, navigation: null, options: null, render: null };
      obj.route = arg0;
      const obj8 = { key: null, name: null };
      ({ name: obj2.key, name: obj2.name } = arg0);
      obj.navigation = closure_15(obj8, false);
      obj.options = {};
      obj.render = function render() { /* body not rendered: F10630 */ };
      return obj;
    }
  }
}
