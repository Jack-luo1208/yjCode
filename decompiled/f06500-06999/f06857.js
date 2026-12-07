function ExpoLinkImpl(arg0) {
  const isPreview = closure_1_6.useIsPreview();
  let children = arg0.children;
  const zoomHref = closure_1_7.useZoomHref(arg0);
  const Children = closure_1_3().default.Children;
  if (Children.count(arg0.children) > 1) {
    const Children2 = closure_1_3().default.Children;
    const toArrayResult = Children2.toArray(arg0.children);
    const found = toArrayResult.filter(() => { /* body not rendered: F9591 */ });
    children = found.length >= 1 ? found[0] : arg0.children;
  }
  const obj = {};
  const jsx = closure_1_2().jsx;
  const BaseExpoRouterLink = closure_1_4.BaseExpoRouterLink;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.href = zoomHref;
  obj.children = children;
  return jsx(BaseExpoRouterLink, obj);
}
