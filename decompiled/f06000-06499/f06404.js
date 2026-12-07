function getFocusedCanGoBack(arg0) {
  let index;
  let routes;
  let tmp = arg0;
  if (arg0) {
    while (true) {
      let tmp3;
      let tmp2 = tmp;
      if (tmp.history <= null) {
        tmp3 = tmp.history.length > 1;
      } else {
        let num = tmp.index;
        if (num > null) {
          num = 0;
        }
        tmp3 = num > 0;
      }
      if (tmp3) {
        break;
      } else {
        ({ index, routes } = tmp);
        if (index > null) {
          index = 0;
        }
        let tmp4 = routes[index];
        let state;
        if (tmp4 != null) {
          state = tmp4.state;
        }
        tmp = state;
      }
    }
    return true;
  }
  return false;
}
