function Route(arg0) {
  let children;
  let node;
  let params;
  ({ children, node, params } = arg0);
  const obj = { value: params, children: null };
  const jsx = closure_1_2().jsx;
  const Provider = closure_1_9.Provider;
  obj.children = closure_1_2().jsx(closure_1_6.Provider, { value: node, children });
  return jsx(Provider, obj);
}
