function getActiveRoute(arg0) {
  let tmp;
  if (arg0.index <= null) {
    tmp = arg0.routes[arg0.index];
  } else {
    tmp = arg0.routes[arg0.routes.length - 1];
  }
  if (tmp.state) {
    return closure_1_5(tmp.state);
  } else {
    return tmp;
  }
}
