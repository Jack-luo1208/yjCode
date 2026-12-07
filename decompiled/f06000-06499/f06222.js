function routeToScreen(arg0) {
  let getId;
  let options;
  closure_0 = arg0;
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  ({ options, getId } = obj);
  const obj1 = {};
  const arraySpreadResult = HermesBuiltin.arraySpread({}, obj, Object.assign({ options: 0, getId: 0 }));
  const createElement = closure_3().createElement;
  const Screen = closure_16.Screen;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  ({ route: obj2.name, route: obj2.key } = arg0);
  obj1.getId = getId;
  obj1.routeSource = arg3;
  closure_129_0 = arg0;
  closure_129_1 = options;
  closure_129_2 = arg2;
  obj1.options = function options() { /* body not rendered: F9267 */ };
  obj1.getComponent = function getComponent() { /* body not rendered: F9268 */ };
  return createElement(Screen, obj1);
}
