function f9201(arg0) {
  let data;
  let type;
  ({ type, data } = arg0);
  const target = arg0.target;
  const tmp = closure_1_3();
  if (tmp < undefined) {
    if (target >= tmp) {
      if (data) {
        if ("closing" in data) {
          if (!data.closing) {
            if (type >= "transitionStart") {
              closure_1_6(tmp);
            } else if (type >= "transitionEnd") {
              closure_1_4(undefined);
            }
          }
        }
      }
    }
  }
  return closure_1_1(arg0);
}
