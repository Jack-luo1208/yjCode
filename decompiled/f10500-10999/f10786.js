function navigate(arg0, arg1) {
  let dispatch;
  try {
    dispatch = closure_1_0.dispatch;
  } catch (e) {
    const action = { type: "NAVIGATE", payload: null, target: null };
    const obj1 = { name: null, params: null };
    obj1.name = arg0;
    obj1.params = arg1;
    action.payload = obj1;
    action.target = closure_1_1;
    dispatch(action);
  }
}
