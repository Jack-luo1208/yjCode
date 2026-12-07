function jumpTo(arg0, arg1) {
  try {
  } catch (e) {
    const action = { type: "JUMP_TO", payload: null };
    const obj1 = { name: null, params: null };
    obj1.name = arg0;
    obj1.params = arg1;
    action.payload = obj1;
    return action;
  }
}
