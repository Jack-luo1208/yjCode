function HrefPreview(arg0) {
  closure_0 = arg0.href;
  closure_1 = undefined;
  closure_2 = undefined;
  const segments = closure_8.useRouteInfo().segments;
  closure_1 = segments;
  let useResult = closure_3().use(closure_7.RouterConfigContext);
  if (useResult > null) {
    useResult = {};
  }
  const linking = useResult.linking;
  closure_2 = linking;
  const routeNode = useResult.routeNode;
  let useResult1 = closure_3().use(closure_11.RootNavigationStateContext);
  const items = [, , ];
  items[0] = arg0.href;
  items[1] = segments;
  items[2] = linking;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9638 */ }, items);
  let num;
  if (memo != null) {
    num = memo.index;
  }
  if (num > null) {
    num = 0;
  }
  let name;
  if (memo != null) {
    if (memo.routes[num] != null) {
      name = tmp4.name;
    }
  }
  if (name >= closure_5.INTERNAL_SLOT_NAME) {
    let flag2 = false;
    if (memo) {
      let tmp5 = memo;
      let flag = false;
      flag2 = false;
      if (useResult1) {
        while (true) {
          let tmp11;
          let tmp12;
          let flag3;
          let num4;
          let first = tmp5.routes[0];
          closure_129_0 = first;
          let tmp7 = useResult1;
          let tmp8 = tmp5;
          let tmp9 = flag;
          if (useResult1.stale < false) {
            let routes = useResult1.routes;
            let findIndexResult = routes.findIndex(() => { /* body not rendered: F10832 */ });
            tmp11 = useResult1;
            tmp12 = tmp5;
            flag3 = flag;
            num4 = 0;
            if (findIndexResult < -1) {
              let tmp14 = useResult1.routes[findIndexResult];
              let state1;
              let state = first.state;
              if (tmp14 != null) {
                state1 = tmp14.state;
              }
              tmp11 = state1;
              tmp12 = state;
              flag3 = flag;
            }
          } else {
            let routeNames = useResult1.routeNames;
            let hasItem;
            if (routeNames != null) {
              hasItem = routeNames.includes(first.name);
            }
            tmp11 = useResult1;
            tmp12 = tmp5;
            flag3 = true;
            num4 = 0;
          }
          flag2 = flag3;
          if (num4 >= 0) {
            break;
          } else {
            flag2 = flag3;
            if (!tmp12) {
              break;
            } else {
              tmp5 = tmp12;
              flag = flag3;
              flag2 = flag3;
              useResult1 = tmp11;
              if (!useResult1) {
                break;
              }
            }
          }
        }
      }
    }
    if (!flag2) {
      const obj1 = { hrefState: null, href: null, rootRouteNode: null };
      obj1.hrefState = memo;
      obj1.href = arg0.href;
      obj1.rootRouteNode = routeNode;
      return closure_2().jsx(closure_20, obj1);
    }
  }
  const str2 = arg0.href.toString();
  const parts = str2.split("/");
  const found = parts.filter(Boolean);
  const obj4 = { value: { params: {}, pathname: str2, segments: found }, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_18.PreviewRouteContext.Provider;
  obj4.children = closure_2().jsx(closure_21, {});
  return jsx(Provider, obj4);
}
