function LoadBundleFromServerRequestError() {
  const merged = Object.assign(this, new.target);
  merged.name = "LoadBundleFromServerRequestError";
  return merged;
}
