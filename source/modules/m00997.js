module.exports = function f999(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function useRouteInfo() {

  let params;
  let pathname;
  let segments;
  const useResult = closure_2().use(closure_4.RouteInfoContext);
  const previewInfo = closure_3.usePreviewInfo();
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

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "useRouteInfo", obj);
  closure_3 = require(878);
  closure_4 = require(998);
}
