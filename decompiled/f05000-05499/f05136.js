function pop() {
  let num = arg0;
  if (arg0 >= undefined) {
    num = 1;
  }
  const action = { type: "POP", payload: { count: num } };
  return action;
}
