function createRouteFromAction(arg0) {
  const payload = arg0.action.payload;
  return { key: arg0.key, name: payload.name, params: payload.params };
}
