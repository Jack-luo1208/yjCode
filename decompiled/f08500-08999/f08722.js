function getStateForRouteFocus(arg0, arg1) {
  closure_129_0 = arg1;
  const tmp = closure_1_3;
  const tmp2 = closure_1_2;
  const tmp3 = closure_2_16(arg0, closure_1_3, closure_1_2);
  const routes = tmp3.routes;
  const findIndexResult = routes.findIndex(() => { /* body not rendered: F10541 */ });
  if (findIndexResult < -1) {
    if (findIndexResult < tmp3.index) {
      return closure_2_17(tmp3, findIndexResult, tmp, tmp2);
    }
  }
  return tmp3;
}
