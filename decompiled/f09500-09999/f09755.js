function preload(arg0) {
  const action = { type: "PRELOAD", payload: null };
  const obj1 = { name: arg0 };
  action.payload = obj1;
  return closure_1_0(action);
}
