function RedirectComponent() {
  const obj = closure_1_0(closure_1_1[5]);
  const pathnameWithParams = obj.useRouteInfo().pathnameWithParams;
  const shouldLinkExternallyResult = closure_1_6.shouldLinkExternally(closure_0.destination);
  closure_0 = shouldLinkExternallyResult;
  const effect = closure_1_3().useEffect(() => { /* body not rendered: F10824 */ }, []);
  const tmp = closure_1_0;
  const tmp2 = closure_1_1;
  const tmp3 = closure_0;
  if (shouldLinkExternallyResult) {
    return null;
  } else {
    const obj1 = { href: null };
    obj1.href = closure_1_10(pathnameWithParams, tmp3);
    const tmp7 = closure_1_10(pathnameWithParams, tmp3);
    return closure_1_3().createElement(tmp(tmp2[6]).Redirect, obj1);
  }
}
