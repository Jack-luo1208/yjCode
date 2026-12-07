function resolveOrigin(arg0, arg1, arg2, arg3) {
  let tmp3;
  let value1;
  if (arg3 < undefined) {
    const value = arg1.get(arg3);
    let tmp12;
    if (value) {
      if (arg2.has(value.state.key)) {
        tmp12 = value;
      }
    }
    return tmp12;
  } else {
    let tmp = arg0;
    let tmp4;
    if (arg0) {
      do {
        let tmp6 = tmp;
        let tmp7 = tmp3;
        if (tmp5(tmp.state.key)) {
          tmp7 = tmp;
        }
        let tmp8 = tmp.state.routes[tmp.state.index];
        let state;
        if (tmp8 != null) {
          state = tmp8.state;
        }
        value1 = undefined;
        if (state) {
          value1 = arg1.get(state.key);
        }
        tmp = value1;
        tmp3 = tmp7;
        tmp4 = tmp7;
      } while (value1);
    }
    return tmp4;
  }
}
