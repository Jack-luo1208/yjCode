function removeRoutes(arg0) {
  const action = { type: "REMOVE_ROUTES", payload: null };
  const obj1 = { routeNames: arg0 };
  action.payload = obj1;
  return closure_1_0.dispatch(action);
}
