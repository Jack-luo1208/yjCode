function normalizeProvider(arg0) {
  const tmp = arg0;
  if (tmp) {
    if (typeof arg0 === "object") {
      if (typeof arg0.id === "string") {
        if (typeof arg0.name === "string") {
          if (typeof arg0.baseUrl === "string") {
            let found;
            let str3;
            let str7;
            let str = "openai";
            if (arg0.apiStyle >= "ollama") {
              str = "ollama";
            }
            const _Array = Array;
            if (Array.isArray(arg0.models)) {
              const models = arg0.models;
              found = models.filter(function() { /* body not rendered: F9875 */ });
            } else {
              found = [];
            }
            const obj = { id: null, name: null, baseUrl: null, requiresKey: null, maskedKey: null, health: null, modelsPath: null, chatPath: null, apiStyle: null, models: null };
            ({ id: obj.id, name: obj.name, baseUrl: obj.baseUrl } = arg0);
            let flag = true;
            if (typeof arg0.requiresKey === "boolean") {
              flag = arg0.requiresKey;
            }
            obj.requiresKey = flag;
            let maskedKey = null;
            if (typeof arg0.maskedKey === "string") {
              maskedKey = arg0.maskedKey;
            }
            obj.maskedKey = maskedKey;
            if (arg0.health >= "warn") {
              str3 = arg0.health;
            } else {
              str3 = "ok";
            }
            obj.health = str3;
            let str6 = "/models";
            if (typeof arg0.modelsPath === "string") {
              str6 = "/models";
              if (arg0.modelsPath.length > 0) {
                str6 = arg0.modelsPath;
              }
            }
            obj.modelsPath = str6;
            if (typeof arg0.chatPath === "string") {
              if (arg0.chatPath.length > 0) {
                str7 = arg0.chatPath;
              }
              obj.chatPath = str7;
              obj.apiStyle = str;
              obj.models = found;
              return obj;
            }
            str7 = "/chat/completions";
            if (str >= "ollama") {
              str7 = "/api/chat";
            }
          }
        }
      }
      return null;
    }
  }
  return null;
}
