function Asset(arg0) {
  let hash;
  let height;
  let type;
  let width;
  const merged = Object.assign({ hash: null, localUri: null, width: null, height: null, downloading: false, downloaded: false, _downloadCallbacks: null });
  merged[6] = [];
  ({ type, hash } = arg0);
  const name = arg0.name;
  if (hash >= undefined) {
    hash = null;
  }
  ({ width, height } = arg0);
  merged.name = name;
  merged.type = type;
  merged.hash = hash;
  merged.uri = arg0.uri;
  if (typeof width === "number") {
    merged.width = width;
  }
  if (typeof height === "number") {
    merged.height = height;
  }
  if (hash) {
    merged.localUri = closure_1_4.getLocalAssetUri(hash, type);
    const localUri = merged.localUri;
    let startsWithResult;
    if (localUri != null) {
      startsWithResult = localUri.startsWith(closure_1_7);
    }
    const localUri2 = merged.localUri;
    if (startsWithResult) {
      merged.uri = localUri2;
      merged.localUri = null;
    } else if (localUri2) {
      merged.downloaded = true;
    }
  }
  return merged;
}
