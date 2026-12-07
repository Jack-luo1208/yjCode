function EmptyRoute() {
  const routeNode = closure_1_3.useRouteNode();
  const jsx = closure_1_2().jsx;
  let contextKey;
  const ToastWrapper = closure_1_4.ToastWrapper;
  const jsx2 = closure_1_2().jsx;
  const Toast = closure_1_4.Toast;
  if (routeNode != null) {
    contextKey = routeNode.contextKey;
  }
  const obj = { children: jsx2(Toast, { warning: true, filename: contextKey, children: "Missing default export" }) };
  return jsx(ToastWrapper, obj);
}
