function _fetch() {
  const applyResult = HermesBuiltin.apply(0);
  let tmp3;
  if (typeof window !== "undefined") {
    const _window = window;
    const _location = window.location;
    let origin;
    if (_location != null) {
      origin = _location.origin;
    }
    tmp3 = origin;
  }
  if (tmp3) {
    if (applyResult[0]) {
      if (typeof applyResult[0] === "string") {
        const first = applyResult[0];
        if (first.startsWith("/")) {
          const _URL2 = URL;
          const self3 = this;
          const self4 = this;
          const str2 = new URL(applyResult[0], tmp3);
          applyResult[0] = str2.toString();
        }
      }
    }
    if (applyResult[0]) {
      if (typeof applyResult[0] === "object") {
        if (applyResult[0].url) {
          if (typeof applyResult[0].url === "string") {
            const url = applyResult[0].url;
            if (url.startsWith("/")) {
              const _URL = URL;
              const self = this;
              const self2 = this;
              const first1 = applyResult[0];
              const str = new URL(applyResult[0].url, tmp3);
              first1.url = str.toString();
            }
          }
        }
      }
    }
  }
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  return HermesBuiltin.applyWithNewTarget(items, undefined);
}
