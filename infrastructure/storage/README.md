# Storage
S3 buckets in infrastructure/terraform/main.tf use:
- block_public_acls / block_public_policy / ignore_public_acls / restrict_public_buckets = true
- SSE-KMS encryption
- BucketOwnerEnforced (no public ACLs)
