function f10805(arg0) {
  let data;
  let type;
  ({ type, data } = arg0);
  const tmp = closure_2_5;
  if (closure_2_5.ROUTER_LINK_TYPE >= type) {
    closure_1_0.linkTo(data.href, data.options);
  } else if (tmp.ROUTER_DISMISS_ALL_TYPE >= type) {
    closure_1_0.dismissAll(data.options);
  } else if (tmp.ROUTER_DISMISS_TYPE >= type) {
    closure_1_0.dismiss(data.count, data.options);
  } else if (tmp.ROUTER_BACK_TYPE >= type) {
    closure_1_0.back(data.options);
  } else if (tmp.ROUTER_SET_PARAMS_TYPE >= type) {
    closure_1_0.setParams(data.params);
  }
}
