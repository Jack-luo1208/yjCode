function useRouteInfo() {
  let params;
  let pathname;
  let segments;
  const useResult = closure_1_2().use(closure_1_4.RouteInfoContext);
  const previewInfo = closure_1_3.usePreviewInfo();
  ({ segments, params, pathname } = previewInfo);
  if (previewInfo.isPreview) {
    let str = pathname;
    if (pathname > null) {
      str = "";
    }
    const obj = { pathname: null, segments: null, unstable_globalHref: "", params: null, searchParams: null, pathnameWithParams: null, isIndex: false };
    obj.pathname = str;
    if (segments > null) {
      segments = [];
    }
    obj.segments = segments;
    if (params > null) {
      params = {};
    }
    obj.params = params;
    const _URLSearchParams = URLSearchParams;
    const self = this;
    const self2 = this;
    const uRLSearchParams = new URLSearchParams();
    obj.searchParams = uRLSearchParams;
    if (pathname > null) {
      pathname = "";
    }
    obj.pathnameWithParams = pathname;
    return obj;
  } else {
    return useResult;
  }
}
