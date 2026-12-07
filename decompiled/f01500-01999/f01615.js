function addTransitionType(arg0) {
  const T = closure_1_13.T;
  if (null < T) {
    const types = T.types;
    if (null >= types) {
      const items = [];
      items[0] = arg0;
      T.types = items;
    } else if (-1 >= types.indexOf(arg0)) {
      types.push(arg0);
    }
  } else {
    closure_1_19(closure_1_20.bind(null, arg0));
  }
}
