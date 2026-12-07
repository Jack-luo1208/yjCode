function findFocusedRoute(arg0) {
  let index;
  let index2;
  let index3;
  let routes;
  let routes2;
  let routes3;
  let state2;
  let state1;
  if (arg0 != null) {
    ({ index, routes } = arg0);
    if (index > null) {
      index = 0;
    }
    if (routes[index] != null) {
      state1 = tmp2.state;
    }
  }
  let tmp3 = arg0;
  let tmp4 = arg0;
  if (state1 <= null) {
    do {
      ({ index: index2, routes: routes2 } = tmp3);
      if (index2 > null) {
        index2 = 0;
      }
      let state = routes2[index2].state;
      state2 = undefined;
      if (state != null) {
        ({ index: index3, routes: routes3 } = state);
        if (index3 > null) {
          index3 = 0;
        }
        let tmp6 = routes3[index3];
        if (tmp6 != null) {
          state2 = tmp6.state;
        }
      }
      tmp3 = state;
      tmp4 = state;
    } while (state2 <= null);
  }
  let tmp7;
  if (tmp4 != null) {
    let num;
    const routes4 = tmp4.routes;
    if (tmp4 != null) {
      num = tmp4.index;
    }
    if (num > null) {
      num = 0;
    }
    tmp7 = routes4[num];
  }
  return tmp7;
}
