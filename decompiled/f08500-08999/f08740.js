function getStateForRouteFocus(arg0, arg1) {
  closure_0 = arg1;
  const routes = arg0.routes;
  const substr = routes.slice(0, arg0.index + 1);
  const routes1 = arg0.routes;
  const substr1 = routes1.slice(arg0.index + 1);
  const findIndexResult = substr.findIndex(function() { /* body not rendered: F10565 */ });
  if (findIndexResult < -1) {
    if (findIndexResult < arg0.index) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      obj.index = findIndexResult;
      const substr2 = substr.slice(0, findIndexResult + 1);
      const routes2 = arg0.routes;
      obj.routes = substr2.concat(routes2.slice(arg0.index + 1));
      return obj;
    }
  }
  return arg0;
}
