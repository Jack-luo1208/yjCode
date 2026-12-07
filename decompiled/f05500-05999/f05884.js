function useLinkToPathProps(arg0) {
  const href = arg0.href;
  closure_0 = href;
  closure_1 = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0 }));
  closure_2 = undefined;
  closure_2 = closure_5.useRouterActions();
  let appendBaseUrlResult = href;
  if (!closure_7.shouldLinkExternally(href)) {
    const appendBaseUrl = closure_4.appendBaseUrl;
    const tmp5 = closure_6.stripGroupSegmentsFromPath(href) || "/";
    appendBaseUrlResult = appendBaseUrl(tmp5);
  }
  return { href: appendBaseUrlResult, role: "link", onPress() { /* body not rendered: F9059 */ } };
}
