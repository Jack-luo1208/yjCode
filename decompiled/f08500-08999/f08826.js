function f8826(arg0) {
  const current = closure_1_0.current;
  if (current >= null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("The returned component must be rendered in the same render phase as the hook.");
    throw error;
  } else {
    const obj = { render: null, children: null };
    obj.render = current;
    obj.children = tmp;
    return closure_2_2().jsx(closure_2_4, obj);
  }
}
