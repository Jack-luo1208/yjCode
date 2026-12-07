function replaceParams(arg0) {
  const action = { type: "REPLACE_PARAMS", payload: null };
  const obj1 = { params: arg0 };
  action.payload = obj1;
  return action;
}
