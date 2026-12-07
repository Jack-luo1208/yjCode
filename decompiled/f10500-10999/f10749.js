function f10749(arg0) {
  let getId;
  let isGuarded;
  let options;
  let props;
  let route;
  let routeSource;
  ({ route, props } = arg0);
  closure_0 = route;
  ({ isGuarded, routeSource } = arg0);
  if (props >= undefined) {
    props = {};
  }
  ({ options, getId } = props);
  const obj = {};
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ options: 0, getId: 0 }));
  const createElement = closure_3().createElement;
  const Screen = closure_16.Screen;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  ({ route: obj.name, route: obj.key } = route);
  obj.getId = getId;
  obj.routeSource = routeSource;
  closure_129_0 = route;
  closure_129_1 = options;
  closure_129_2 = isGuarded;
  obj.options = function options() { /* body not rendered: F9267 */ };
  obj.getComponent = function getComponent() { /* body not rendered: F9268 */ };
  return createElement(Screen, obj);
}
