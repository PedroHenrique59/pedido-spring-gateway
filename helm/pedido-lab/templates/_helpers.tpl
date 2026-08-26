{{- define "pedido-lab.fullname" -}}
{{- printf "%s-%s" .Release.Name "pedido-lab" | trunc 63 | trimSuffix "-" }}
{{- end }}
