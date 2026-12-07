function replace(arg0, arg1) {
  const action = { type: "REPLACE", payload: null };
  const obj1 = { name: arg0, params: arg1 };
  action.payload = obj1;
  return action;
}
